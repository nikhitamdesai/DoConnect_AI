import axios from "axios";
const BASE_URL = "http://localhost:8080";
export const checkModeration = (data) => {
    return axios.post(`${BASE_URL}/api/moderation/check`,data);
};