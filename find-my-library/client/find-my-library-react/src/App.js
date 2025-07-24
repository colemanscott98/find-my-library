import { Route, BrowserRouter as Router, Routes } from "react-router-dom";
import Navbar from "./Navbar";
import Home from "./Home";
import NotFound from "./NotFound";
import Login from "./Login";
import UserAccount from "./UserAccount";
import AdminAccount from "./AdminAccount";
import Account from "./Account";
import BookSearch from "./BookSearch";
import Manage from "./Manage";
import FindALibrary from "./FindLibrary";
import LibrariesList from "./LibrariesList";
import BookSearchResults from "./BookSearchResults";
import AboutUs from "./AboutUs";
import AddBook from "./AddABook";
import LibraryForm from "./LibraryForm";
import CheckedOutBooks from "./CheckedOutBooks";
import BooksList from "./BooksList";
import DonateBook from "./DonateABook";
import Checkout from "./Checkout";
import LibraryBooksList from "./LibraryBooksList";
import Register from "./Register";

function App() {
  return (
    <>
      <Router>
        <Navbar/>
        <Routes>
          <Route path="/" element={<Home/>}/>
          <Route path="/login" element={<Login/>}/>
          <Route path="/account" element={<Account/>}/>
          <Route path="/account/user" element={<UserAccount/>}/>
          <Route path="/account/admin" element={<AdminAccount/>}/>
          <Route path="/account/user/checkout" element={<Checkout/>}/>
          <Route path="/account/user/checked-out-books" element={<CheckedOutBooks/>}/>
          <Route path="/account/admin/checked-out-books" element={<CheckedOutBooks/>}/>
          <Route path="/account/admin/manage" element={<Manage/>}/>
          <Route path="/account/admin/manage/libraries" element={<LibrariesList/>}/>
          <Route path="/account/admin/manage/libraries/add" element={<LibraryForm/>}/>
          <Route path="/account/admin/manage/libraries/edit/:id" element={<LibraryForm/>}/>
          <Route path="/account/admin/manage/books" element={<BooksList/>}/>
          <Route path="/account/admin/manage/books/add" element={<AddBook/>}/>
          <Route path="/book-search" element={<BookSearch/>}/>
          <Route path="/book-search/results" element={<BookSearchResults/>}/>
          <Route path="/find-a-library" element={<FindALibrary/>}/>
          <Route path="/find-a-library/:libraryId" element={<LibraryBooksList/>}/>
          <Route path="/donate-a-book" element={<DonateBook/>}/>
          <Route path="/about-us" element={<AboutUs/>}/>
          <Route path="/register" element={<Register/>}/>
          <Route path="*" element={<NotFound/>}/>
        </Routes>
      </Router>
    </>
  )
}

export default App;
