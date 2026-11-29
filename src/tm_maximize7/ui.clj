(ns tm-maximize7.ui
  (:require
   [ring.adapter.jetty :refer [run-jetty]]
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


(defn handler [request]
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body (str (html-page))})


(defn run-ui [_opts]
  (run-jetty handler {:port 3000 :join? false}))




