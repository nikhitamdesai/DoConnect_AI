import axios from "axios";
 
const BASE_URL =
"http://localhost:8080";
 
export const saveQuestion =
(data) => {
 
  return axios.post(
 
    `${BASE_URL}/api/questions`,
 
    data
  );
};
 
export const getAllQuestions =
() => {
 
  return axios.get(
 
    `${BASE_URL}/api/questions`
  );
};
 