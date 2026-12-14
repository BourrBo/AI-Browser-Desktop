// __scrt_get_show_window_mode @ 14002740c

/* Library Function - Single Match
    __scrt_get_show_window_mode
   
   Library: Visual Studio 2019 Release */

WORD __scrt_get_show_window_mode(void)

{
  WORD WVar1;
  _STARTUPINFOW local_78;
  
  FUN_140028d10((undefined1 (*) [32])&local_78,0,0x68);
  GetStartupInfoW(&local_78);
  WVar1 = 10;
  if (((byte)local_78.dwFlags & 1) != 0) {
    WVar1 = local_78.wShowWindow;
  }
  return WVar1;
}

