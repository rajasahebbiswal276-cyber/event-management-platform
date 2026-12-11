import { createContext, useContext, useMemo, useState } from "react";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [token, setToken] = useState(() => localStorage.getItem("token"));
  const [organization, setOrganization] = useState(() => {
    try {
      return JSON.parse(localStorage.getItem("organization") || "null");
    } catch {
      return null;
    }
  });

  const login = (data) => {
    const org = {
      id: data.organizationId,
      name: data.organizationName,
      email: data.email
    };
    localStorage.setItem("token", data.token);
    localStorage.setItem("organization", JSON.stringify(org));
    setToken(data.token);
    setOrganization(org);
  };

  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("organization");
    setToken(null);
    setOrganization(null);
  };

  const value = useMemo(() => ({
    token, organization, isAuthenticated: Boolean(token), login, logout
  }), [token, organization]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  return useContext(AuthContext);
}
