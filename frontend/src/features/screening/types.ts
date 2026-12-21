export type movieSum = {
    movieId: number;
    title: string;
    duration: number

}

export type hallSum = {
    hallId: number; 
    name: string;
    rowCount: number;
    seatsPerRow: number;
}

export type screeningResponse = {
    screeningId: number, 
    startTime: string,
    price: number;
    movie: movieSum
    hall: hallSum
}
