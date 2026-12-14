// FUN_14000e918 @ 14000e918

float FUN_14000e918(longlong param_1,longlong *param_2,int param_3,ulong *param_4)

{
  ulong uVar1;
  ulong *puVar2;
  float fVar3;
  ulonglong uVar4;
  
  puVar2 = __doserrno();
  uVar1 = *puVar2;
  *puVar2 = 0;
  fVar3 = (float)FUN_140033804(param_1,param_2);
  *param_4 = *puVar2;
  *puVar2 = uVar1;
  if (param_3 != 0) {
    uVar4 = FUN_14002ef00();
    fVar3 = fVar3 * (float)uVar4;
  }
  return fVar3;
}

