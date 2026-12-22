
export default function screeningList({movieId}: {movieId: number}){
    const {screenings, loading, error} = useScreenings(movieId);
}