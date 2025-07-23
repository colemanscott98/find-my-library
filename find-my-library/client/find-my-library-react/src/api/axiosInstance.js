import axios from "axios";

const api = axios.create({
    baseURL: "http://localhost:8080"
});

api.interceptors.request.use(
    (config) => {
        const token = localStorage.getItem("token");
        if (token) {
            config.headers.Authorization = `Bear ${token}`;
        }
        return config
    },
    (error) => Promise.reject(error)
);

export default api;


// Usage in other components
// import api from "./api"; // Import the configured axios instance

// const fetchProtectedData = async () => {
//   try {
//     const response = await api.get("/protected-endpoint");
//     console.log(response.data);
//   } catch (error) {
//     console.error("Error fetching protected data:", error);
//   }
// };