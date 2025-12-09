import logo from './logo.svg';
import './App.css';
import {BrowserRouter as Router, Routes, Route, Link, useNavigate} from "react-router-dom"
import List from './Components/List';
import View from './Components/View';
import Update from './Components/Update';
import Post from './Components/Post';

function App() {
  return (
    <div>
      <Routes>
        <Route path='/' element={<List/>}/>
        <Route path='/View/:id' element={<View/>}/>
        <Route path='/Update/:id' element={<Update/>}/>
        <Route path='/Post' element={<Post/>}/>
      </Routes>
    </div>
  );
}

export default App;
