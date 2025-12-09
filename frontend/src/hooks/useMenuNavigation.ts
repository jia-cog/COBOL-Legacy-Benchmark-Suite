import { useState, useCallback } from 'react';
import { useNavigate } from 'react-router-dom';
import { MenuOption, MenuState, MENU_ITEMS } from '../types/menu.types';

/**
 * Custom hook for menu navigation
 * Manages menu state and navigation between different sections
 */
const useMenuNavigation = () => {
  const navigate = useNavigate();

  const [menuState, setMenuState] = useState<MenuState>({
    currentOption: null,
    isLoading: false,
    errorMessage: null,
    previousOption: null,
  });

  const handleNavigate = useCallback(
    (option: MenuOption): void => {
      if (option === 'EXIT') {
        setMenuState((prev) => ({
          ...prev,
          currentOption: 'EXIT',
          previousOption: prev.currentOption,
        }));
        navigate('/');
        return;
      }

      const menuItem = MENU_ITEMS.find((item) => item.id === option);
      if (menuItem) {
        setMenuState((prev) => ({
          ...prev,
          currentOption: option,
          previousOption: prev.currentOption,
          isLoading: true,
        }));

        navigate(menuItem.path);

        setMenuState((prev) => ({
          ...prev,
          isLoading: false,
        }));
      }
    },
    [navigate]
  );

  const setError = useCallback((message: string | null): void => {
    setMenuState((prev) => ({
      ...prev,
      errorMessage: message,
    }));
  }, []);

  const clearError = useCallback((): void => {
    setMenuState((prev) => ({
      ...prev,
      errorMessage: null,
    }));
  }, []);

  const goBack = useCallback((): void => {
    if (menuState.previousOption) {
      handleNavigate(menuState.previousOption);
    } else {
      navigate('/');
    }
  }, [menuState.previousOption, handleNavigate, navigate]);

  return {
    menuState,
    handleNavigate,
    setError,
    clearError,
    goBack,
  };
};

export default useMenuNavigation;
