(ns test-runner
  (:require [clojure.java.io :as io]
            [clojure.string :as str]
            [clojure.test :as test]))

(defn- test-namespaces []
  (->> (file-seq (io/file "test"))
       (filter #(and (.isFile %)
                     (str/ends-with? (.getName %) "_test.clj")))
       (map #(-> (.getPath %)
                 (str/replace-first #"^test/" "")
                 (str/replace #"\.clj$" "")
                 (str/replace "/" ".")
                 (str/replace "_" "-")
                 symbol))
       sort))

(defn -main [& _]
  (let [namespaces (test-namespaces)]
    (apply require namespaces)
    (let [{:keys [fail error]} (apply test/run-tests namespaces)]
      (shutdown-agents)
      (when (pos? (+ fail error))
        (System/exit 1)))))
