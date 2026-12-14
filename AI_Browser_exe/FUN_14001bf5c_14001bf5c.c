// FUN_14001bf5c @ 14001bf5c

longlong *
FUN_14001bf5c(longlong *param_1,int *param_2,int param_3,undefined1 (*param_4) [32],
             undefined4 param_5,undefined1 (*param_6) [32],undefined8 *param_7)

{
  int iVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  longlong *plVar4;
  undefined1 (*pauVar5) [32];
  undefined1 (*pauVar6) [32];
  longlong local_118 [17];
  undefined **local_90 [13];
  
  *param_1 = (longlong)param_2;
  *(int *)(param_1 + 1) = param_3;
  pauVar5 = (undefined1 (*) [32])(param_1 + 2);
  *(longlong *)*pauVar5 = 0;
  param_1[3] = 0;
  param_1[4] = 0;
  param_1[5] = 0;
  uVar2 = FUN_14002d22c(param_4);
  FUN_140001934((undefined8 *)pauVar5,(undefined8 *)param_4,uVar2);
  *(undefined4 *)(param_1 + 6) = param_5;
  pauVar6 = (undefined1 (*) [32])(param_1 + 7);
  *(longlong *)*pauVar6 = 0;
  param_1[8] = 0;
  param_1[9] = 0;
  param_1[10] = 0;
  uVar2 = FUN_14002d22c(param_6);
  FUN_140001934((undefined8 *)pauVar6,(undefined8 *)param_6,uVar2);
  plVar4 = param_1 + 0xb;
  *plVar4 = 0;
  param_1[0xc] = 0;
  param_1[0xd] = 0;
  param_1[0xe] = 0;
  puVar3 = param_7;
  if (7 < (ulonglong)param_7[3]) {
    puVar3 = (undefined8 *)*param_7;
  }
  FUN_140001b00(plVar4,puVar3,param_7[2]);
  iVar1 = *param_2;
  *(bool *)(param_1 + 0xf) = iVar1 <= param_3;
  if (iVar1 <= param_3) {
    FUN_140002e14(local_118,1);
    FUN_1400012f0(local_118,"Entering ");
    if (7 < (ulonglong)param_1[0xe]) {
      plVar4 = (longlong *)*plVar4;
    }
    FUN_14000230c(local_118,plVar4,param_1[0xd]);
    if (7 < (ulonglong)param_1[10]) {
      pauVar6 = *(undefined1 (**) [32])*pauVar6;
    }
    if (7 < (ulonglong)param_1[5]) {
      pauVar5 = *(undefined1 (**) [32])*pauVar5;
    }
    FUN_140006fb4(*param_1,(int)param_1[1],pauVar5,(int)param_1[6],pauVar6,(longlong)local_118);
    FUN_140003a14((longlong)local_90);
    local_90[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_90);
  }
  return param_1;
}

