// FUN_14004262c @ 14004262c

undefined8 FUN_14004262c(uint param_1,longlong param_2)

{
  BOOL BVar1;
  DWORD DVar2;
  longlong lVar3;
  longlong lVar4;
  HANDLE hObject;
  undefined8 uVar5;
  
  lVar3 = FUN_14004a1e4(param_1);
  if (lVar3 != -1) {
    if (((param_1 == 1) && ((*(byte *)(DAT_140074170 + 200) & 1) != 0)) ||
       ((param_1 == 2 && ((*(byte *)(DAT_140074170 + 0x80) & 1) != 0)))) {
      lVar3 = FUN_14004a1e4(2);
      lVar4 = FUN_14004a1e4(1);
      if (lVar4 == lVar3) goto LAB_14004264e;
    }
    hObject = (HANDLE)FUN_14004a1e4(param_1);
    BVar1 = CloseHandle(hObject);
    if (BVar1 == 0) {
      DVar2 = GetLastError();
      goto LAB_1400426ac;
    }
  }
LAB_14004264e:
  DVar2 = 0;
LAB_1400426ac:
  FUN_14004a128(param_1);
  *(undefined1 *)
   ((&DAT_140074170)[(longlong)(int)param_1 >> 6] + 0x38 + (ulonglong)(param_1 & 0x3f) * 0x48) = 0;
  if (DVar2 == 0) {
    uVar5 = 0;
  }
  else {
    FUN_14002fe60(DVar2,param_2);
    uVar5 = 0xffffffff;
  }
  return uVar5;
}

