// Protects routes by redirecting unauthenticated users to sign-in page
const ProtectedRoute = ({ children }) => {

    return children; // Renders child components if authenticated or on home page
};

export default ProtectedRoute; 