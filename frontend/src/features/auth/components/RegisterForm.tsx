import { useState, type SubmitEvent } from "react";
import { TextField } from "../../../shared/ui";
import Button from "../../../shared/ui/components/Button";
import useRegister from "../hooks/useRegister";


export default function RegisterForm(){
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [firstName, setFirstName] = useState('');

    const {register, loading, error} = useRegister();

    function handleSubmit(event: SubmitEvent<HTMLFormElement>){
        event.preventDefault();
        register({email, password, firstName});
    }
    return (
        <form onSubmit={handleSubmit}>
            <TextField 
                label="FirstName"
                onChange={setFirstName}
                value={firstName}
            />  
            <TextField 
                label="Email"
                type="email"
                onChange={setEmail}
                value={email}
            />
            <TextField
                label="Password"
                type="password"
                onChange={setPassword}
                value={password}
            />

            <Button type="submit" disabled={loading}>
                {loading?"Registering...": "Register"}
            </Button>
        </form>
    )
}