import { Route, BrowserRouter as Router, Routes } from "react-router-dom";
import GoogleMap from './GoogleMap';
import NavBar from "./NavBar";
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
import UpdateLibrary from "./UpdateLibrary";
import AddLibrary from "./AddLibrary";
import CheckedOutBooks from "./CheckedOutBooks";
import BooksList from "./BooksList";
import DonateBook from "./DonateABook";

function App() {
  return (
    <>
      <Router>
        <NavBar/>
        <Routes>
          <Route path="/" element={<Home/>}/>
          <Route path="/login" element={<Login/>}/>
          <Route path="/account" element={<Account/>}/>
          <Route path="/account/checked-out-books" element={<CheckedOutBooks/>}/>
          <Route path="/account/user" element={<UserAccount/>}/>
          <Route path="/account/admin" element={<AdminAccount/>}/>
          <Route path="/account/admin/manage" element={<Manage/>}/>
          <Route path="/account/admin/manage/libraries" element={<LibrariesList/>}/>
          <Route path="/account/admin/manage/libraries/add" element={<AddLibrary/>}/>
          <Route path="/account/admin/manage/libraries/update" element={<UpdateLibrary/>}/>
          <Route path="/account/admin/manage/books" element={<BooksList/>}/>
          <Route path="/account/admin/manage/books/add" element={<AddBook/>}/>
          <Route path="/book-search" element={<BookSearch/>}/>
          <Route path="/book-search/results" element={<BookSearchResults/>}/>
          <Route path="/find-a-library" element={<FindALibrary/>}/>
          <Route path="/donate-a-book" element={<DonateBook/>}/>
          <Route path="/about-us" element={<AboutUs/>}/>
          <Route path="*" element={<NotFound/>}/>
        </Routes>
      </Router>
    </>
  )
}

export default App;
