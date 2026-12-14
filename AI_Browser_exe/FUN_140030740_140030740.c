// FUN_140030740 @ 140030740

/* WARNING: Removing unreachable block (ram,0x00014003090c) */

undefined8 FUN_140030740(char *param_1,longlong *param_2,char *param_3)

{
  char cVar1;
  longlong lVar2;
  char *pcVar3;
  ulong *puVar4;
  undefined8 uVar5;
  longlong lVar6;
  ulong uVar7;
  
  lVar2 = 0;
  do {
    lVar6 = lVar2;
    cVar1 = *param_1;
    if ((cVar1 != (&DAT_14005cfb0)[lVar6]) && (cVar1 != (&DAT_14005cfb4)[lVar6])) {
      *param_2 = *param_2 + -1;
      if ((cVar1 != '\0') && (*(char *)*param_2 != cVar1)) {
        puVar4 = __doserrno();
        *puVar4 = 0x16;
        FUN_14002d030();
      }
      uVar5 = 7;
      goto LAB_140030921;
    }
    cVar1 = *(char *)*param_2;
    *param_2 = (longlong)((char *)*param_2 + 1);
    *param_1 = cVar1;
    lVar2 = lVar6 + 1;
  } while (lVar6 + 1 != 3);
  lVar2 = *param_2;
  uVar7 = (int)lVar6 + 0x14;
  *param_2 = lVar2 + -1;
  if ((cVar1 != '\0') && (*(char *)(lVar2 + -1) != cVar1)) {
    puVar4 = __doserrno();
    *puVar4 = uVar7;
    FUN_14002d030();
  }
  param_3 = (char *)*param_2;
  cVar1 = *param_3;
  *param_2 = (longlong)(param_3 + 1);
  *param_1 = cVar1;
  pcVar3 = (char *)*param_2;
  if (cVar1 == '(') {
    cVar1 = *pcVar3;
    *param_2 = (longlong)(pcVar3 + 1);
    *param_1 = cVar1;
    uVar5 = FUN_140030974(param_1,param_2);
    if ((char)uVar5 != '\0') {
      lVar2 = *param_2;
      cVar1 = *param_1;
      *param_2 = lVar2 + -1;
      if ((cVar1 != '\0') && (*(char *)(lVar2 + -1) != cVar1)) {
        puVar4 = __doserrno();
        *puVar4 = uVar7;
        FUN_14002d030();
      }
      return 5;
    }
    uVar5 = FUN_14003092c(param_1,param_2);
    cVar1 = *param_1;
    if ((char)uVar5 != '\0') {
      lVar2 = *param_2;
      *param_2 = lVar2 + -1;
      if ((cVar1 != '\0') && (*(char *)(lVar2 + -1) != cVar1)) {
        puVar4 = __doserrno();
        *puVar4 = uVar7;
        FUN_14002d030();
      }
      return 6;
    }
    while (cVar1 != ')') {
      if (cVar1 == '\0') {
        *param_2 = *param_2 + -1;
LAB_14003091c:
        uVar5 = 4;
LAB_140030921:
        *param_1 = '\0';
        *param_2 = (longlong)param_3;
        return uVar5;
      }
      if ((((9 < (byte)(cVar1 - 0x30U)) && (0x19 < (byte)(cVar1 + 0x9fU))) &&
          (0x19 < (byte)(cVar1 + 0xbfU))) && (cVar1 != '_')) {
        *param_2 = *param_2 + -1;
        if (*(char *)*param_2 != cVar1) {
          puVar4 = __doserrno();
          *puVar4 = uVar7;
          FUN_14002d030();
        }
        goto LAB_14003091c;
      }
      cVar1 = *(char *)*param_2;
      *param_2 = (longlong)((char *)*param_2 + 1);
      *param_1 = cVar1;
    }
  }
  else {
    *param_2 = (longlong)(pcVar3 + -1);
    if ((cVar1 != '\0') && (pcVar3[-1] != cVar1)) {
      puVar4 = __doserrno();
      *puVar4 = uVar7;
      FUN_14002d030();
    }
    *param_1 = '\0';
    *param_2 = (longlong)param_3;
  }
  return 4;
}

