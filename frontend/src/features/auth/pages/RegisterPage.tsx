import { Link } from "react-router-dom";
import RegisterForm from "../components/RegisterForm";

export default function RegisterPage(){
    return (
        <div>
            <h1>Register Page</h1>
            <RegisterForm />
            <p>
                Already have account? <Link to="/login">Login</Link>
            </p>
        </div>
    )
}