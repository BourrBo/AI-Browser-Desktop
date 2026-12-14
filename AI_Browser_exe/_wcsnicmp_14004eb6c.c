// _wcsnicmp @ 14004eb6c

/* Library Function - Single Match
    _wcsnicmp
   
   Library: Visual Studio 2019 Release */

int __cdecl _wcsnicmp(wchar_t *_Str1,wchar_t *_Str2,size_t _MaxCount)

{
  int iVar1;
  ulong *puVar2;
  
  if (DAT_140073fa4 != 0) {
    iVar1 = FUN_14004ebb4(_Str1,_Str2,_MaxCount,(__crt_locale_pointers *)0x0);
    return iVar1;
  }
  if ((_Str1 != (wchar_t *)0x0) && (_Str2 != (wchar_t *)0x0)) {
    iVar1 = __ascii_wcsnicmp((ushort *)_Str1,(ushort *)_Str2,_MaxCount);
    return iVar1;
  }
  puVar2 = __doserrno();
  *puVar2 = 0x16;
  FUN_14002d030();
  return 0x7fffffff;
}

