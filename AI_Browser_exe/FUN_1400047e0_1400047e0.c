// FUN_1400047e0 @ 1400047e0

longlong * FUN_1400047e0(longlong *param_1,longlong *param_2,longlong *param_3)

{
  longlong *plVar1;
  longlong *plVar2;
  undefined8 *puVar3;
  longlong lVar4;
  longlong *plVar5;
  longlong *plVar6;
  longlong *plVar7;
  
  param_1[1] = param_1[1] + 1;
  plVar1 = (longlong *)*param_1;
  plVar6 = (longlong *)*param_2;
  param_3[1] = (longlong)plVar6;
  if (plVar6 == plVar1) {
    *plVar1 = (longlong)param_3;
    plVar1[1] = (longlong)param_3;
    plVar1[2] = (longlong)param_3;
    *(undefined1 *)(param_3 + 3) = 1;
  }
  else {
    if ((int)param_2[1] == 0) {
      plVar6[2] = (longlong)param_3;
      if (plVar6 == (longlong *)plVar1[2]) {
        plVar1[2] = (longlong)param_3;
      }
    }
    else {
      *plVar6 = (longlong)param_3;
      if (plVar6 == (longlong *)*plVar1) {
        *plVar1 = (longlong)param_3;
      }
    }
    lVar4 = param_3[1];
    plVar6 = param_3;
    while (*(char *)(lVar4 + 0x18) == '\0') {
      plVar5 = (longlong *)plVar6[1];
      lVar4 = *(longlong *)plVar5[1];
      if (plVar5 == (longlong *)lVar4) {
        lVar4 = ((longlong *)plVar5[1])[2];
        if (*(char *)(lVar4 + 0x18) != '\0') {
          plVar7 = (longlong *)plVar5[2];
          if (plVar6 == plVar7) {
            plVar5[2] = *plVar7;
            if (*(char *)(*plVar7 + 0x19) == '\0') {
              *(longlong **)(*plVar7 + 8) = plVar5;
            }
            plVar7[1] = plVar5[1];
            if (plVar5 == (longlong *)*(longlong *)(*param_1 + 8)) {
              *(longlong **)(*param_1 + 8) = plVar7;
            }
            else {
              plVar6 = (longlong *)plVar5[1];
              if (plVar5 == (longlong *)*plVar6) {
                *plVar6 = (longlong)plVar7;
              }
              else {
                plVar6[2] = (longlong)plVar7;
              }
            }
            *plVar7 = (longlong)plVar5;
            plVar5[1] = (longlong)plVar7;
            plVar6 = plVar5;
          }
          *(undefined1 *)(plVar6[1] + 0x18) = 1;
          *(undefined1 *)(*(longlong *)(plVar6[1] + 8) + 0x18) = 0;
          plVar5 = *(longlong **)(plVar6[1] + 8);
          plVar7 = (longlong *)*plVar5;
          *plVar5 = plVar7[2];
          if (*(char *)(plVar7[2] + 0x19) == '\0') {
            *(longlong **)(plVar7[2] + 8) = plVar5;
          }
          plVar7[1] = plVar5[1];
          if (plVar5 == *(longlong **)(*param_1 + 8)) {
            *(longlong **)(*param_1 + 8) = plVar7;
          }
          else {
            plVar2 = (longlong *)plVar5[1];
            if (plVar5 == (longlong *)plVar2[2]) {
              plVar2[2] = (longlong)plVar7;
            }
            else {
              *plVar2 = (longlong)plVar7;
            }
          }
          plVar7[2] = (longlong)plVar5;
          goto LAB_1400049e7;
        }
LAB_140004918:
        *(undefined1 *)(plVar5 + 3) = 1;
        *(undefined1 *)(lVar4 + 0x18) = 1;
        *(undefined1 *)(*(longlong *)(plVar6[1] + 8) + 0x18) = 0;
        plVar6 = *(longlong **)(plVar6[1] + 8);
      }
      else {
        if (*(char *)(lVar4 + 0x18) == '\0') goto LAB_140004918;
        plVar7 = (longlong *)*plVar5;
        if (plVar6 == plVar7) {
          *plVar5 = plVar7[2];
          if (*(char *)(plVar7[2] + 0x19) == '\0') {
            *(longlong **)(plVar7[2] + 8) = plVar5;
          }
          plVar7[1] = plVar5[1];
          if (plVar5 == (longlong *)*(longlong *)(*param_1 + 8)) {
            *(longlong **)(*param_1 + 8) = plVar7;
          }
          else {
            puVar3 = (undefined8 *)plVar5[1];
            if (plVar5 == (longlong *)puVar3[2]) {
              puVar3[2] = plVar7;
            }
            else {
              *puVar3 = plVar7;
            }
          }
          plVar7[2] = (longlong)plVar5;
          plVar5[1] = (longlong)plVar7;
          plVar6 = plVar5;
        }
        *(undefined1 *)(plVar6[1] + 0x18) = 1;
        *(undefined1 *)(*(longlong *)(plVar6[1] + 8) + 0x18) = 0;
        plVar5 = *(longlong **)(plVar6[1] + 8);
        plVar7 = (longlong *)plVar5[2];
        plVar5[2] = *plVar7;
        if (*(char *)(*plVar7 + 0x19) == '\0') {
          *(longlong **)(*plVar7 + 8) = plVar5;
        }
        plVar7[1] = plVar5[1];
        if (plVar5 == *(longlong **)(*param_1 + 8)) {
          *(longlong **)(*param_1 + 8) = plVar7;
        }
        else {
          puVar3 = (undefined8 *)plVar5[1];
          if (plVar5 == (longlong *)*puVar3) {
            *puVar3 = plVar7;
          }
          else {
            puVar3[2] = plVar7;
          }
        }
        *plVar7 = (longlong)plVar5;
LAB_1400049e7:
        plVar5[1] = (longlong)plVar7;
      }
      lVar4 = plVar6[1];
    }
    *(undefined1 *)(plVar1[1] + 0x18) = 1;
  }
  return param_3;
}

