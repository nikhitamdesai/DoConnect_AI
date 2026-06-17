import axios from "axios";
const BASE_URL = "http://localhost:8085";
export const getRecommendations = (tag) => {
    return axios.get(`${BASE_URL}/recommend/${tag}`);
};