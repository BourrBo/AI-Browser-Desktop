// FUN_14000607c @ 14000607c

longlong FUN_14000607c(longlong *param_1,undefined4 param_2,int *param_3)

{
  int *piVar1;
  uint7 uVar3;
  longlong lVar2;
  undefined1 local_18 [16];
  
  piVar1 = (int *)(**(code **)(*param_1 + 0x18))(param_1,local_18,param_2);
  uVar3 = (uint7)((ulonglong)piVar1 >> 8);
  if ((*(longlong *)(*(longlong *)(piVar1 + 2) + 8) == *(longlong *)(*(longlong *)(param_3 + 2) + 8)
      ) && (*piVar1 == *param_3)) {
    lVar2 = CONCAT71(uVar3,1);
  }
  else {
    lVar2 = (ulonglong)uVar3 << 8;
  }
  return lVar2;
}

