// FUN_14003ddc0 @ 14003ddc0

void FUN_14003ddc0(wchar_t *param_1,rsize_t param_2,wchar_t *param_3)

{
  errno_t eVar1;
  
  eVar1 = wcscpy_s(param_1,param_2,param_3);
  if (eVar1 == 0) {
    if (param_3[0x40] != L'\0') {
      FUN_14003e578(param_1,param_2,2,&DAT_14005dea0);
    }
    if (param_3[0x80] != L'\0') {
      FUN_14003e578(param_1,param_2,2,&DAT_140057474);
    }
    return;
  }
                    /* WARNING: Subroutine does not return */
  _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
}

