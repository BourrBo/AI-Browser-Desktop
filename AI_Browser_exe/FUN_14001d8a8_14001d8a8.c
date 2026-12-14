// FUN_14001d8a8 @ 14001d8a8

void FUN_14001d8a8(LPSYSTEMTIME param_1)

{
  DWORD DVar1;
  
  GetLocalTime(param_1);
  DVar1 = GetCurrentProcessId();
  param_1[1].wDayOfWeek = (short)DVar1;
  param_1[1].wDay = (short)(DVar1 >> 0x10);
  DVar1 = GetCurrentThreadId();
  param_1[1].wYear = (short)DVar1;
  param_1[1].wMonth = (short)(DVar1 >> 0x10);
  *(wchar_t **)&param_1[1].wHour = u_Unknown_1400710c0;
  return;
}

