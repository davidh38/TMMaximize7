# configure security groups and rout first 80 / 443 / 84443 for me
# 
dnf install -y git
dnf install -y java-21-amazon-corretto-devel
curl -L -O https://github.com/clojure/brew-install/releases/latest/download/linux-install.sh
chmod +x linux-install.sh
./linux-install.sh
git clone https://github.com/davidh38/TMMaximize7.git
dnf install -y certbot
sudo certbot certonly --standalone -d www.doppelkopf.me

sudo openssl pkcs12 -export \
  -in    /etc/letsencrypt/live/www.doppelkopf.me/fullchain.pem \
  -inkey /etc/letsencrypt/live/www.doppelkopf.me/privkey.pem \
  -out   /home/ec2-user/keystore.p12 -name jetty -passout pass:CHANGE_ME
sudo chown ec2-user: /home/ec2-user/keystore.p12

sudo useradd -r -m -d /opt/keycloak keycloak
cd /tmp
curl -L -O https://github.com/keycloak/keycloak/releases/download/26.8.2/keycloak-26.8.2.tar.gz
sudo tar -xzf keycloak-26.8.2.tar.gz -C /opt/keycloak --strip-components=1
sudo chown -R keycloak:keycloak /opt/keycloak

sudo install -o keycloak -m 600 /etc/letsencrypt/live/www.doppelkopf.me/fullchain.pem /opt/keycloak/conf/
sudo install -o keycloak -m 600 /etc/letsencrypt/live/www.doppelkopf.me/privkey.pem /opt/keycloak/conf/
ls -l /opt/keycloak/conf/

sudo -u keycloak /opt/keycloak/bin/kc.sh bootstrap-admin user

sudo -u keycloak nohup /opt/keycloak/bin/kc.sh start \
  --hostname=https://www.doppelkopf.me:8443 \
  --https-certificate-file=/opt/keycloak/conf/fullchain.pem \
  --https-certificate-key-file=/opt/keycloak/conf/privkey.pem \
  > /var/log/keycloak.log 2>&1 &

# let jetty use 443
sudo sysctl -w net.ipv4.ip_unprivileged_port_start=443
echo 'net.ipv4.ip_unprivileged_port_start=443' | sudo tee /etc/sysctl.d/99-ports.conf   # keep it after reboot