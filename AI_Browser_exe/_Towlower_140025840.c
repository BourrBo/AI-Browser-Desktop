// _Towlower @ 140025840

/* Library Function - Single Match
    _Towlower
   
   Library: Visual Studio 2019 Release */

wchar_t __cdecl _Towlower(wchar_t param_1,_Ctypevec *param_2)

{
  int iVar1;
  wchar_t local_res8 [8];
  wchar_t local_res18 [8];
  
  if (param_1 != L'\xffff') {
    if ((param_2->_LocaleName == (wchar_t *)0x0) && ((ushort)param_1 < 0x100)) {
      if ((ushort)(param_1 + L'﾿') < 0x1a) {
        param_1 = param_1 + L' ';
      }
    }
    else {
      local_res8[0] = param_1;
      local_res18[0] = param_1;
      iVar1 = __crtLCMapStringW(param_2->_LocaleName,0x100,local_res8,1,local_res18,1);
      param_1 = local_res18[0];
      if (iVar1 == 0) {
        param_1 = local_res8[0];
      }
    }
  }
  return param_1;
}

