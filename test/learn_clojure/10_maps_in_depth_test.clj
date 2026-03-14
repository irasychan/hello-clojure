(ns learn-clojure.10-maps-in-depth-test
  (:require [clojure.test :refer [deftest is testing]]
            [learn-clojure.10-maps-in-depth :as ex]))

(deftest building-maps-test
  (testing "person"
    (is (= {:name "Alice" :age 30 :email "a@b.com"}
           (ex/person "Alice" 30 "a@b.com"))))
  (testing "add-field"
    (is (= {:a 1 :b 2} (ex/add-field {:a 1} :b 2)))))

(deftest updating-maps-test
  (testing "birthday"
    (is (= {:name "A" :age 31} (ex/birthday {:name "A" :age 30}))))
  (testing "rename"
    (is (= {:name "B" :age 30} (ex/rename {:name "A" :age 30} "B")))))

(deftest nested-maps-test
  (testing "set-city"
    (is (= {:address {:city "Boston" :state "NY"}}
           (ex/set-city {:address {:city "NYC" :state "NY"}} "Boston"))))
  (testing "increment-score"
    (is (= {:player {:name "A" :score 15}}
           (ex/increment-score {:player {:name "A" :score 10}} 5)))))

(deftest merging-test
  (testing "merge-defaults"
    (is (= {:color :blue :size :large}
           (ex/merge-defaults {:color :red :size :large} {:color :blue}))))
  (testing "sum-inventories"
    (is (= {:a 4 :b 2 :c 4}
           (ex/sum-inventories {:a 1 :b 2} {:a 3 :c 4})))))

(deftest transforming-maps-test
  (testing "select-contact-info"
    (is (= {:name "Alice" :email "a@b.com"}
           (ex/select-contact-info {:name "Alice" :age 30 :email "a@b.com"}))))
  (testing "map-values"
    (is (= {:a 2 :b 3} (ex/map-values inc {:a 1 :b 2})))))
