// FUN_14001ec10 @ 14001ec10

longlong * FUN_14001ec10(longlong *param_1,DWORD param_2,LPCVOID param_3)

{
  undefined1 (*pauVar1) [32];
  uint uVar2;
  ulonglong uVar3;
  longlong lVar4;
  undefined1 (*local_res18 [2]) [32];
  
  lVar4 = 0;
  local_res18[0] = (undefined1 (*) [32])0x0;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 7;
  *(undefined2 *)param_1 = 0;
  uVar2 = FormatMessageW((-(uint)(param_3 != (LPCVOID)0x0) & 0x800) + 0x1300,param_3,param_2,0,
                         (LPWSTR)local_res18,0,(va_list *)0x0);
  if (uVar2 == 0) {
    if (param_3 != (LPCVOID)0x0) {
      uVar2 = FormatMessageW(0x1300,(LPCVOID)0x0,param_2,0,(LPWSTR)local_res18,0,(va_list *)0x0);
      if (uVar2 != 0) goto LAB_14001ecdd;
    }
    uVar3 = FUN_14002d22c((undefined1 (*) [32])L"No description available");
    FID_conflict_assign(param_1,(undefined8 *)L"No description available",uVar3);
  }
  else {
LAB_14001ecdd:
    pauVar1 = local_res18[0];
    uVar3 = (ulonglong)uVar2;
    do {
      if (*(ushort *)(*local_res18[0] + lVar4) < 0x20) {
        *(undefined2 *)(*local_res18[0] + lVar4) = 0x20;
      }
      lVar4 = lVar4 + 2;
      uVar3 = uVar3 - 1;
    } while (uVar3 != 0);
    if (uVar2 != 0) {
      lVar4 = (ulonglong)uVar2 * 2;
      do {
        if ((0x20 < *(ushort *)(*local_res18[0] + lVar4)) &&
           (*(short *)(*local_res18[0] + lVar4) != 0x2e)) break;
        *(undefined2 *)(*local_res18[0] + lVar4) = 0;
        lVar4 = lVar4 + -2;
        uVar2 = uVar2 - 1;
      } while (uVar2 != 0);
    }
    uVar3 = FUN_14002d22c(local_res18[0]);
    FID_conflict_assign(param_1,(undefined8 *)pauVar1,uVar3);
    LocalFree(local_res18[0]);
  }
  return param_1;
}

