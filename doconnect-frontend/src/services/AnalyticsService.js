import axios from "axios";
const BASE_URL ="http://localhost:8080";
export const getAnalytics = () => {
    return axios.get(`${BASE_URL}/api/analytics/summary`);
};