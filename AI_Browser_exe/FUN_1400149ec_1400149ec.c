// FUN_1400149ec @ 1400149ec

undefined8 *
FUN_1400149ec(undefined8 param_1,undefined8 *param_2,undefined8 *param_3,byte param_4,
             longlong param_5)

{
  longlong *plVar1;
  byte *pbVar2;
  undefined8 uVar3;
  uint uVar4;
  int iVar5;
  
  if (param_5 != 0) {
    plVar1 = (longlong *)param_3[1];
    do {
      if (plVar1 == (longlong *)0x0) {
LAB_140014a6b:
        *(undefined1 *)param_3 = 1;
      }
      else {
        if (*(longlong *)plVar1[8] == 0) {
          iVar5 = 0;
        }
        else {
          iVar5 = *(int *)plVar1[0xb];
        }
        uVar4 = (uint)param_4;
        if (iVar5 < 1) {
          uVar4 = (**(code **)(*plVar1 + 0x18))(plVar1,param_4);
        }
        else {
          *(int *)plVar1[0xb] = *(int *)plVar1[0xb] + -1;
          pbVar2 = *(byte **)plVar1[8];
          *(byte **)plVar1[8] = pbVar2 + 1;
          *pbVar2 = param_4;
        }
        if (uVar4 == 0xffffffff) goto LAB_140014a6b;
      }
      param_5 = param_5 + -1;
    } while (param_5 != 0);
  }
  uVar3 = param_3[1];
  *param_2 = *param_3;
  param_2[1] = uVar3;
  return param_2;
}

