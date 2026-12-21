import { http } from "../../../shared/api/httpClient";
import { type screeningResponse } from "../index";
export const screeningsApi = {
    getScreening: (id: number) => http<screeningResponse>(`/booking/${id}`)
}