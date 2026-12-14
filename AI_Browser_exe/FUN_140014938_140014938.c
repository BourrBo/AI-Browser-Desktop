// FUN_140014938 @ 140014938

undefined8 *
FUN_140014938(undefined8 param_1,undefined8 *param_2,undefined8 *param_3,byte *param_4,
             longlong param_5)

{
  byte bVar1;
  longlong *plVar2;
  byte *pbVar3;
  undefined8 uVar4;
  uint uVar5;
  int iVar6;
  
  if (param_5 != 0) {
    plVar2 = (longlong *)param_3[1];
    do {
      if (plVar2 == (longlong *)0x0) {
LAB_1400149ba:
        *(undefined1 *)param_3 = 1;
      }
      else {
        bVar1 = *param_4;
        if (*(longlong *)plVar2[8] == 0) {
          iVar6 = 0;
        }
        else {
          iVar6 = *(int *)plVar2[0xb];
        }
        uVar5 = (uint)bVar1;
        if (iVar6 < 1) {
          uVar5 = (**(code **)(*plVar2 + 0x18))(plVar2,bVar1);
        }
        else {
          *(int *)plVar2[0xb] = *(int *)plVar2[0xb] + -1;
          pbVar3 = *(byte **)plVar2[8];
          *(byte **)plVar2[8] = pbVar3 + 1;
          *pbVar3 = bVar1;
        }
        if (uVar5 == 0xffffffff) goto LAB_1400149ba;
      }
      param_4 = param_4 + 1;
      param_5 = param_5 + -1;
    } while (param_5 != 0);
  }
  uVar4 = param_3[1];
  *param_2 = *param_3;
  param_2[1] = uVar4;
  return param_2;
}

