// FUN_14004bc60 @ 14004bc60

uint FUN_14004bc60(wchar_t *param_1,longlong param_2)

{
  int iVar1;
  uint uVar2;
  LCTYPE LVar3;
  uint local_res8 [2];
  
  if (((param_1 == (wchar_t *)0x0) || (*param_1 == L'\0')) ||
     (iVar1 = wcscmp(param_1,L"ACP"), iVar1 == 0)) {
    LVar3 = 0x20001004;
  }
  else {
    iVar1 = _wcsicmp(param_1,L"utf8");
    if (iVar1 == 0) {
      return 0xfde9;
    }
    iVar1 = _wcsicmp(param_1,L"utf-8");
    if (iVar1 == 0) {
      return 0xfde9;
    }
    iVar1 = wcscmp(param_1,L"OCP");
    if (iVar1 != 0) {
      uVar2 = FUN_14003fb70((longlong)param_1);
      return uVar2;
    }
    LVar3 = 0x2000000b;
  }
  iVar1 = FUN_140041b30((ushort *)(param_2 + 600),LVar3,(LPWSTR)local_res8,2);
  if (iVar1 == 0) {
    return 0;
  }
  if ((int)local_res8[0] < 3) {
    return 0xfde9;
  }
  return local_res8[0];
}

