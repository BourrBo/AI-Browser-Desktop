// FUN_14003a9a0 @ 14003a9a0

int FUN_14003a9a0(LPWSTR param_1,ulonglong param_2,int param_3)

{
  int iVar1;
  ulong *puVar2;
  byte *pbVar3;
  
  if ((param_1 == (LPWSTR)0x0) || (param_2 == 0)) {
    puVar2 = __doserrno();
    *puVar2 = 0x16;
    FUN_14002d030();
    iVar1 = 0x16;
  }
  else {
    pbVar3 = FUN_14003a934((longlong)param_3);
    iVar1 = FUN_140046318((ulonglong *)0x0,param_1,param_2,pbVar3,0xffffffffffffffff);
    if ((iVar1 == 0x16) || (iVar1 == 0x22)) {
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    if (iVar1 == 0x50) {
      iVar1 = 0;
    }
  }
  return iVar1;
}

