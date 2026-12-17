(ns clj-synapses.parallel-test
  (:require [clojure.test :refer :all]
            [clj-synapses.net :as net]))

(def input-values [0.3 -0.2])

(def expected-output [0.7])

(deftest test-par-predict-matches-predict
  (let [network (net/->net [2 3 1] 42)]
    (is (= (net/predict network input-values)
           (net/par-predict network input-values)))))

(deftest test-par-fit-matches-fit
  (let [serial (net/->net [2 3 1] 42)
        parallel (net/->net [2 3 1] 42)]
    (is (= (net/fit serial 0.5 input-values expected-output)
           (net/par-fit parallel 0.5 input-values expected-output)))
    (is (= (net/predict serial input-values)
           (net/predict parallel input-values)))))
