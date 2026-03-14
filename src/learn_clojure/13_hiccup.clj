(ns learn-clojure.13-hiccup
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 13: Hiccup (HTML as Data)
;; ============================================================
;;
;; In Clojure(Script), HTML is represented as plain data using
;; "Hiccup" syntax — nested vectors that describe elements.
;;
;;   [:tag {:attr "val"} children...]
;;
;; Examples:
;;   [:div "hello"]                     => <div>hello</div>
;;   [:a {:href "/home"} "click"]       => <a href="/home">click</a>
;;   [:ul [:li "one"] [:li "two"]]      => <ul><li>one</li><li>two</li></ul>
;;
;; Shorthand (CSS-style):
;;   [:div#main]                        => <div id="main"></div>
;;   [:p.intro "text"]                  => <p class="intro">text</p>
;;   [:div#app.container.dark]          => <div id="app" class="container dark">
;;
;; Hiccup is just vectors and maps — you can use ALL of Clojure
;; to generate it: map, for, if, when, let, etc.
;;
;; This is how Logseq builds its entire UI via Rum components.
;; ============================================================

;; --- Exercise 13.1: Basic elements ---

(defn greeting-div
  "Return hiccup for: <div>Hello, World!</div>"
  []
  [:div "Hello, World!"])

(defn link-to
  "Return hiccup for a link: <a href=\"url\">text</a>
   Example: (link-to \"/home\" \"Home\") => [:a {:href \"/home\"} \"Home\"]"
  [url text]
  [:a {:href url} text])

(defn image
  "Return hiccup for: <img src=\"url\" alt=\"description\" />
   Example: (image \"cat.png\" \"A cat\") => [:img {:src \"cat.png\" :alt \"A cat\"}]"
  [src alt]
  [:img {:src src :alt alt}])

;; --- Exercise 13.2: Nesting ---

(defn nav-bar
  "Given a list of [url label] pairs, return a nav with links.
   Example: (nav-bar [[\"/home\" \"Home\"] [\"/about\" \"About\"]])
   => [:nav [:a {:href \"/home\"} \"Home\"] [:a {:href \"/about\"} \"About\"]]
   Hint: use `into` to build up the vector."
  [links]
  (into [:nav] (map (fn [[url label]] [:a {:href url} label]) links)))

(nav-bar [["/home" "Home"] ["/about" "About"]])

(defn unordered-list
  "Given a collection of items, return a <ul> with <li> for each.
   Example: (unordered-list [\"a\" \"b\" \"c\"])
   => [:ul [:li \"a\"] [:li \"b\"] [:li \"c\"]]"
  [items]
  (into [:ul] (map (fn [item] [:li item]) items)))

(unordered-list ["a" "b" "c"])

;; --- Exercise 13.3: Conditional rendering ---

(defn maybe-error
  "If message is not nil, return [:div.error message].
   Otherwise return nil.
   Example: (maybe-error \"Oops\") => [:div.error \"Oops\"]
            (maybe-error nil) => nil"
  [message]
  (when message
    [:div.error message]))

(defn login-status
  "If user is not nil, return [:span (str \"Welcome, \" user)]
   Otherwise return [:a {:href \"/login\"} \"Log in\"]
   Example: (login-status \"Alice\") => [:span \"Welcome, Alice\"]
            (login-status nil) => [:a {:href \"/login\"} \"Log in\"]"
  [user]
  (if user
    [:span (str "Welcome, " user)]
    [:a {:href "/login"} "Log in"]))

;; --- Exercise 13.4: Dynamic content with map ---

(defn todo-list
  "Given a list of maps like [{:text \"Buy milk\" :done true} ...],
   render a <ul> where each item is:
     [:li {:class (if done \"done\" \"pending\")} text]
   Example: (todo-list [{:text \"A\" :done true} {:text \"B\" :done false}])
   => [:ul [:li {:class \"done\"} \"A\"] [:li {:class \"pending\"} \"B\"]]"
  [todos]
  (into [:ul]
        (map (fn [{:keys [text done]}]
               [:li {:class (if done "done" "pending")} text]) todos)))

(defn table-row
  "Given a vector of cell values, return a <tr> with <td> for each.
   Example: (table-row [\"a\" \"b\" \"c\"])
   => [:tr [:td \"a\"] [:td \"b\"] [:td \"c\"]]"
  [cells]
  (into [:tr]
        (map (fn [cell] [:td cell]) cells)))

(defn data-table
  "Given a header row and a list of data rows, return a full table.
   Example: (data-table [\"Name\" \"Age\"] [[\"Alice\" 30] [\"Bob\" 25]])
   => [:table
       [:thead [:tr [:th \"Name\"] [:th \"Age\"]]]
       [:tbody [:tr [:td \"Alice\"] [:td 30]]
               [:tr [:td \"Bob\"] [:td 25]]]]"
  [headers rows]
  [:table
   [:thead (into [:tr] (map (fn [header] [:th header]) headers))]
   (into [:tbody] (map (fn [row] (table-row row)) rows))])

;; --- Exercise 13.5: Composing components ---

(defn card
  "Build a card component:
   [:div.card
     [:h2.card-title title]
     [:p.card-body body]]"
  [title body]
  [:div.card
   [:h2.card-title title]
   [:p.card-body body]])

(defn card-list
  "Given a list of {:title ... :body ...} maps, render a list of cards.
   Use the `card` function above.
   Example: (card-list [{:title \"T1\" :body \"B1\"}])
   => [:div.card-list [:div.card [:h2.card-title \"T1\"] [:p.card-body \"B1\"]]]"
  [cards-data]
  (into [:div.card-list]
        (map (fn [{:keys [title body]}] (card title body)) cards-data)))
