// FUN_14001b9e4 @ 14001b9e4

longlong FUN_14001b9e4(undefined8 *param_1,longlong param_2,int *param_3,undefined8 param_4)

{
  int iVar1;
  LPVOID pvVar2;
  ulong *puVar3;
  char *pcVar4;
  longlong lVar5;
  longlong lVar6;
  int *piVar7;
  
  lVar5 = 0;
  pvVar2 = (LPVOID)0x0;
  if (param_2 == 0) {
    lVar5 = 0;
  }
  else {
    lVar6 = param_2;
    piVar7 = param_3;
    iVar1 = (*(code *)param_1[1])(param_2);
    if (0 < iVar1) {
      pvVar2 = _malloc_base((longlong)iVar1);
      if (pvVar2 == (LPVOID)0x0) {
        puVar3 = __doserrno();
        pcVar4 = FUN_14003aa30(*puVar3);
        FUN_14001ba90((longlong)pcVar4,lVar6,piVar7,param_4);
      }
      else {
        lVar5 = (*(code *)param_1[2])(param_2,pvVar2,iVar1);
        if ((lVar5 != 0) && (pvVar2 = (LPVOID)0x0, param_3 != (int *)0x0)) {
          *param_3 = iVar1;
        }
      }
    }
    (*(code *)*param_1)(param_2);
    FUN_14002d0c8(pvVar2);
  }
  return lVar5;
}

