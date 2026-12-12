(ns tm-maximize7.ui
  (:require
   [ring.adapter.jetty :refer [run-jetty]]
   [tm-maximize7.auth :as auth]
   [ring.middleware.session :refer [wrap-session]]
   [ring.middleware.params :refer [wrap-params]]
   [ring.util.response :refer [response redirect]]
   [hiccup2.core :refer [html]]
   [garden.core :refer [css]]))


(defn generate-css []
  (css
   [:body {:font-family "Arial, sans-serif"
           :background-color "#f0f0f0"
           :margin "0"
           :padding "0"}]
   [:h1 {:color "#333"
         :text-align "center"}]
   [:p {:color "#666"
        :text-align "center"}]))

(defn html-page []
  (html
   [:html
    [:head
     [:title "TM Maximize7"]
     [:style (generate-css)]]
    [:body
     [:h1 "Welcome to TM Maximize7!"]
     [:p "This is a simple web application built with Clojure and Ring."]
     [:p "You can add more content here as needed."]]]))


(defn dashboard [request]
  (response "Welcome to your dashboard!"))

(defn handler [request]
  (case (:uri request)
    "/" (response "Welcome")

    "/dashboard"
    ((auth/wrap-authenticated dashboard) request)

    "/authenticated"
    (response "Authentication callback completed")

    "/logout"
    (assoc (redirect "/") :session nil)

    {:status 404 :body "Not found"}))

;  {:status 200
;   :headers {"Content-Type" "text/html"}
;   :body (str (html-page))})


(defn run-ui [_opts]
  (run-jetty
   (-> handler
       auth/wrap-keycloak
       wrap-session
       wrap-params)
   {:http?         false                      ; no plain HTTP
    :ssl?          true
    :ssl-port      443
    :keystore      "/home/ec2-user/keystore.p12"
    :keystore-type "PKCS12"
    :key-password  (System/getenv "KEYSTORE_PASSWORD")
    :join?         false}))


;(def app
;  (-> handler
;      auth/wrap-keycloak
;      wrap-session
;      wrap-params))
