import { useState } from "react";
import { useNavigate } from "react-router-dom";
import type { RegisterRequest } from "../types";
import { ApiError } from "../../../shared/api/ApiError";
import { useAuth } from "../../../context/AuthContext";
import { authApi } from "../api/authApi";


export default function useRegister(){
    const {login} = useAuth();
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState<string | null>(null);

    const navigate = useNavigate();

    async function register(request:RegisterRequest) {
        setLoading(true);
        setError(null);

        try{
            await authApi.register(request);
            await login({email: request.email, password: request.password})
            navigate("/movies");
        }catch (e){
            setError(e instanceof ApiError && e.status === 401
                ? 'Email already in use'
                : "Something went wrong, please try again")
        }finally{
            setLoading(false);
        }
    }

    return {register, loading, error};
}