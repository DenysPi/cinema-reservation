import { useEffect, useState } from "react";
import type { screeningResponse } from "../index";
import { screeningsApi } from "../api/screeningsApi";

export function useScreenings(movieId: number){
    const [screenings, setScreenings] = useState<Screeing[]>([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState<string | null>(null);


    useEffect(() => {
        setLoading(true);
        setError(null);
        screeningsApi.getScreening(movieId)
            .then(setScreenings)
            .catch((e: Error) => setError(e.message))

    }, [movieId])
}