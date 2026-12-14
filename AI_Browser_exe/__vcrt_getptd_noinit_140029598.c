// __vcrt_getptd_noinit @ 140029598

/* Library Function - Single Match
    __vcrt_getptd_noinit
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

longlong __vcrt_getptd_noinit(void)

{
  DWORD dwErrCode;
  longlong lVar1;
  
  if (DAT_140071390 == -1) {
    lVar1 = 0;
  }
  else {
    dwErrCode = GetLastError();
    lVar1 = __vcrt_FlsGetValue(DAT_140071390);
    SetLastError(dwErrCode);
    if (lVar1 == -1) {
      lVar1 = 0;
    }
  }
  return lVar1;
}

