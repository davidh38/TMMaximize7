dnf install -y git
dnf install -y java-21-amazon-corretto-devel
curl -L -O https://github.com/clojure/brew-install/releases/latest/download/linux-install.sh
chmod +x linux-install.sh
./linux-install.sh
git clone https://github.com/davidh38/TMMaximize7.git
dnf install -y certbot
openssl pkcs12 -export -in /etc/letsencrypt/live/www.doppelkopf.me/fullchain.pem -inkey /etc/letsencrypt/live/www.doppelkopf.me/privkey.pem -out /root/keystore.p12 -passout pass:CHANGE_ME
