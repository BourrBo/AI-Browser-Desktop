// FUN_14001b90c @ 14001b90c

void FUN_14001b90c(longlong param_1)

{
  code *pcVar1;
  longlong lVar2;
  longlong lVar3;
  ulonglong uVar4;
  ulonglong uVar5;
  
  lVar3 = *(longlong *)(param_1 + 0x40);
  lVar2 = *(longlong *)(param_1 + 0x38);
  uVar4 = 0;
  uVar5 = uVar4;
  if (0x1f < (ulonglong)(lVar3 - lVar2)) {
    do {
      if (((ulonglong)(*(longlong *)(param_1 + 0x58) - *(longlong *)(param_1 + 0x50) >> 5) <= uVar5)
         || ((ulonglong)(lVar3 - lVar2 >> 5) <= uVar5)) {
        FUN_14001a524();
        pcVar1 = (code *)swi(3);
        (*pcVar1)();
        return;
      }
      FUN_14002348c((LPCWSTR)(lVar2 + uVar4),(LPCWSTR)(uVar4 + *(longlong *)(param_1 + 0x50)));
      lVar3 = *(longlong *)(param_1 + 0x40);
      uVar5 = uVar5 + 1;
      lVar2 = *(longlong *)(param_1 + 0x38);
      uVar4 = uVar4 + 0x20;
    } while (uVar5 != lVar3 - lVar2 >> 5);
  }
  return;
}

