(ns tm-maximize7.persistence


  [:require [next.jdbc :as jdbc]
   [next.jdbc.sql :as sql]])



(defn save-data [data]
  (spit "./src/tm_maximize7/data.edn" (pr-str data)))

(defn load-data []
  (read-string (slurp "./src/tm_maximize7/data.edn")))


(load-data)



(def db
  (jdbc/get-datasource
   {:dbtype "sqlite"
    :dbname "app.db"}))


(jdbc/execute! db
               ["CREATE TABLE IF NOT EXISTS users (
      id INTEGER PRIMARY KEY,
      name TEXT NOT NULL,
      age INTEGER
    )"])



(sql/insert! db :users
             {:name "Peter"
              :age 30})

(jdbc/execute! db ["SELECT * FROM users"])