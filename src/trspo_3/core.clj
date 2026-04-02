(ns trspo-3.core
  (:gen-class))

(def ^:private max-n 10000000)

(defn- next-step [n]
  (if (even? n) (/ n 2) (+ (* n 3) 1)))

(defn- collatz-steps
  ([n]
   (collatz-steps n 0))
  ([n acc]
   (if (= n 1) acc (recur (next-step n) (inc acc)))))

(defn -main [& args]
  (let [start    (System/nanoTime)
        results  (pmap collatz-steps (range 1 (inc max-n)))
        total    (reduce + results)
        elapsed  (/ (- (System/nanoTime) start) 1e9)
        average  (double (/ total max-n))]
    (println (str "Total steps: " total))
    (println (str "Average steps: " average))
    (println (str "Time: " elapsed "s"))))
