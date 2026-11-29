(ns tm-maximize7.persistence)


(defn save-data [data]
  (spit "./src/tm-maximize7/data.edn" (pr-str data)))

(defn load-data []
  (read-string (slurp "./src/tm-maximize7/data.edn")))