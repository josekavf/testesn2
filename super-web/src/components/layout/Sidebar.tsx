import { Link, useLocation } from "react-router-dom";
import { Users, Package, ShieldCheck, LayoutDashboard, ChevronDown } from "lucide-react";
import { useState } from "react";
import { cn } from "@/lib/utils";

export function Sidebar() {
  const location = useLocation();
  const [isCadastrosOpen, setIsCadastrosOpen] = useState(true);

  const menuItems = [
    { label: "Dashboard", icon: LayoutDashboard, path: "/" },
  ];

  const cadastrosItems = [
    { label: "Clientes", icon: Users, path: "/clientes" },
    { label: "Produtos", icon: Package, path: "/produtos" },
    { label: "Usuários", icon: ShieldCheck, path: "/usuarios" },
  ];

  return (
    <div className="w-64 bg-slate-900 text-white h-screen flex flex-col">
      <div className="p-6 text-2xl font-bold border-b border-slate-800">
        Supermarket
      </div>
      
      <nav className="flex-1 p-4 space-y-2">
        {menuItems.map((item) => (
          <Link
            key={item.path}
            to={item.path}
            className={cn(
              "flex items-center space-x-3 p-3 rounded-lg transition-colors",
              location.pathname === item.path ? "bg-slate-800 text-blue-400" : "hover:bg-slate-800"
            )}
          >
            <item.icon size={20} />
            <span>{item.label}</span>
          </Link>
        ))}

        <div>
          <button
            onClick={() => setIsCadastrosOpen(!isCadastrosOpen)}
            className="w-full flex items-center justify-between p-3 rounded-lg hover:bg-slate-800 transition-colors"
          >
            <div className="flex items-center space-x-3">
              <span className="text-slate-400 font-semibold text-xs uppercase tracking-wider">Cadastros</span>
            </div>
            <ChevronDown size={16} className={cn("transition-transform", !isCadastrosOpen && "-rotate-90")} />
          </button>
          
          {isCadastrosOpen && (
            <div className="mt-2 space-y-1 pl-4">
              {cadastrosItems.map((item) => (
                <Link
                  key={item.path}
                  to={item.path}
                  className={cn(
                    "flex items-center space-x-3 p-2 rounded-lg transition-colors text-sm",
                    location.pathname === item.path ? "bg-slate-800 text-blue-400" : "hover:bg-slate-800"
                  )}
                >
                  <item.icon size={18} />
                  <span>{item.label}</span>
                </Link>
              ))}
            </div>
          )}
        </div>
      </nav>
    </div>
  );
}
