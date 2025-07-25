import { Route, BrowserRouter as Router, Routes} from "react-router-dom";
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
import ProtectedRoute from "./ProtectedRoute"; 
import Register from "./Register";

function App() {
  return (
    <>
      <Router>
        <Navbar/>
        <Routes>
          {/* Public Routes */}
          <Route path="/" element={<Home/>}/>
          <Route path="/login" element={<Login/>}/>
          <Route path="/about-us" element={<AboutUs/>}/>
          <Route path="*" element={<NotFound/>}/>
          <Route path="/register" element={<Register/>}/>

          {/* Public Routes */}
          <Route path="/account" element={<ProtectedRoute><Account/></ProtectedRoute>}/>
          <Route path="/account/user" element={<ProtectedRoute><UserAccount/></ProtectedRoute>}/>
          <Route path="/account/admin" element={<ProtectedRoute><AdminAccount/></ProtectedRoute>}/>
          <Route path="/account/user/checkout" element={<ProtectedRoute><Checkout/></ProtectedRoute>}/>
          <Route path="/account/user/checked-out-books" element={<ProtectedRoute><CheckedOutBooks/></ProtectedRoute>}/>
          <Route path="/account/admin/checked-out-books" element={<ProtectedRoute><CheckedOutBooks/></ProtectedRoute>}/>
          <Route path="/account/admin/manage" element={<ProtectedRoute><Manage/></ProtectedRoute>}/>
          <Route path="/account/admin/manage/libraries" element={<ProtectedRoute><LibrariesList/></ProtectedRoute>}/>
          <Route path="/account/admin/manage/libraries/add" element={<ProtectedRoute><LibraryForm/></ProtectedRoute>}/>
          <Route path="/account/admin/manage/libraries/edit/:id" element={<ProtectedRoute><LibraryForm/></ProtectedRoute>}/>
          <Route path="/account/admin/manage/books" element={<ProtectedRoute><BooksList/></ProtectedRoute>}/>
          <Route path="/account/admin/manage/books/add" element={<ProtectedRoute><AddBook/></ProtectedRoute>}/>
          <Route path="/account/admin/manage/books/add/:libraryId" element={<ProtectedRoute><AddBook/></ProtectedRoute>}/>
          <Route path="/book-search" element={<ProtectedRoute><BookSearch/></ProtectedRoute>}/>
          <Route path="/book-search/results" element={<ProtectedRoute><BookSearchResults/></ProtectedRoute>}/>
          <Route path="/find-a-library" element={<ProtectedRoute><FindALibrary/></ProtectedRoute>}/>
          <Route path="/find-a-library/:libraryId" element={<ProtectedRoute><LibraryBooksList/></ProtectedRoute>}/>
          <Route path="/donate-a-book" element={<ProtectedRoute><DonateBook/></ProtectedRoute>}/>
        </Routes>
      </Router>
    </>
  )
}

export default App;
