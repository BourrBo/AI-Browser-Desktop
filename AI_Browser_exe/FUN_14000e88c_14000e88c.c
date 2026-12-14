// FUN_14000e88c @ 14000e88c

double FUN_14000e88c(longlong param_1,longlong *param_2,int param_3,ulong *param_4)

{
  ulong uVar1;
  ulong *puVar2;
  double dVar3;
  double dVar4;
  
  puVar2 = __doserrno();
  uVar1 = *puVar2;
  *puVar2 = 0;
  dVar3 = (double)FUN_1400337fc(param_1,param_2);
  *param_4 = *puVar2;
  *puVar2 = uVar1;
  if (param_3 != 0) {
    dVar4 = (double)FUN_14002d600((double)param_3);
    dVar3 = dVar3 * dVar4;
  }
  return dVar3;
}

