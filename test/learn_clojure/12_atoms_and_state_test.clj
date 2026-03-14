(ns learn-clojure.12-atoms-and-state-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.12-atoms-and-state :as ex]))

(deftest creating-reading-test
  (testing "make-counter"
    (let [c (ex/make-counter)]
      (is (= 0 @c))
      (is (instance? clojure.lang.Atom c))))
  (testing "read-atom"
    (is (= 42 (ex/read-atom (atom 42))))))

(deftest reset-swap-test
  (testing "set-value!"
    (let [a (atom 0)]
      (is (= 99 (ex/set-value! a 99)))
      (is (= 99 @a))))
  (testing "increment!"
    (let [a (atom 5)]
      (is (= 6 (ex/increment! a)))
      (is (= 6 @a))))
  (testing "add-to-atom!"
    (let [a (atom 10)]
      (is (= 15 (ex/add-to-atom! a 5)))
      (is (= 15 @a)))))

(deftest atoms-with-collections-test
  (testing "add-item!"
    (let [a (atom [1 2])]
      (is (= [1 2 3] (ex/add-item! a 3)))
      (is (= [1 2 3] @a))))
  (testing "remove-first!"
    (let [a (atom [1 2 3])]
      (is (= [2 3] (ex/remove-first! a)))
      (is (= [2 3] @a)))))

(deftest atoms-with-maps-test
  (testing "update-name!"
    (let [a (atom {:name "Alice" :age 30})]
      (is (= {:name "Bob" :age 30} (ex/update-name! a "Bob")))))
  (testing "add-field!"
    (let [a (atom {:a 1})]
      (is (= {:a 1 :b 2} (ex/add-field! a :b 2))))))

(deftest counter-service-test
  (testing "counter service"
    (let [svc (ex/make-counter-service)]
      (is (= 0 ((:read svc))))
      (is (= 1 ((:increment svc))))
      (is (= 2 ((:increment svc))))
      (is (= 1 ((:decrement svc))))
      (is (= 1 ((:read svc))))
      (is (= 0 ((:reset svc))))
      (is (= 0 ((:read svc)))))))
