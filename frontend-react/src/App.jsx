import './App.css'
import HeaderComponent from './components/HeaderComponent'
import FooterComponent from './components/FooterComponent'
import { ListEmployeeComponent } from './components/ListEmployeeComponent'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import AddEmployee from './components/AddEmployee'

function App() {
	return <>
		<BrowserRouter>
			<HeaderComponent />
			<Routes>
				<Route path='/' element={<ListEmployeeComponent />} />
				<Route path='/employees' element={<ListEmployeeComponent />} />
				<Route path='/add-employee' element={<AddEmployee />} />
				<Route path='/update-employee/:id' element={<AddEmployee />} />
				<Route path='/delete-employee/:id' element={<AddEmployee />} />
			</Routes>
			<FooterComponent />
		</BrowserRouter>
	</>
}
export default App
