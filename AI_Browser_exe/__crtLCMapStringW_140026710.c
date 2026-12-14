// __crtLCMapStringW @ 140026710

/* Library Function - Single Match
    __crtLCMapStringW
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

int __cdecl
__crtLCMapStringW(LPCWSTR _LocaleName,DWORD _DWMapFlag,LPCWSTR _LpSrcStr,int _CchSrc,
                 LPWSTR _LpDestStr,int _CchDest)

{
  int iVar1;
  int iVar2;
  ulonglong uVar3;
  
  iVar2 = _CchSrc;
  if (0 < _CchSrc) {
    uVar3 = FUN_14002d358((undefined1 (*) [32])_LpSrcStr,(longlong)_CchSrc);
    iVar1 = (int)uVar3;
    iVar2 = iVar1 + 1;
    if (_CchSrc <= iVar1) {
      iVar2 = iVar1;
    }
  }
  iVar2 = LCMapStringEx(_LocaleName,_DWMapFlag,_LpSrcStr,iVar2,_LpDestStr,_CchDest,
                        (LPNLSVERSIONINFO)0x0,(LPVOID)0x0,0);
  return iVar2;
}

