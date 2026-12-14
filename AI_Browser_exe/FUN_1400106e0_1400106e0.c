// FUN_1400106e0 @ 1400106e0

undefined1 FUN_1400106e0(longlong *param_1,longlong *param_2)

{
  longlong *plVar1;
  short sVar2;
  
  if ((char)param_1[1] == '\0') {
    plVar1 = (longlong *)*param_1;
    if (plVar1 == (longlong *)0x0) {
LAB_14001073e:
      *param_1 = 0;
    }
    else {
      if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
        sVar2 = (**(code **)(*plVar1 + 0x30))();
      }
      else {
        sVar2 = **(short **)plVar1[7];
      }
      if (sVar2 == -1) goto LAB_14001073e;
      *(short *)((longlong)param_1 + 10) = sVar2;
    }
    *(undefined1 *)(param_1 + 1) = 1;
  }
  if ((char)param_2[1] != '\0') goto LAB_140010788;
  plVar1 = (longlong *)*param_2;
  if (plVar1 == (longlong *)0x0) {
LAB_140010780:
    *param_2 = 0;
  }
  else {
    if ((*(short **)plVar1[7] == (short *)0x0) || (*(int *)plVar1[10] < 1)) {
      sVar2 = (**(code **)(*plVar1 + 0x30))();
    }
    else {
      sVar2 = **(short **)plVar1[7];
    }
    if (sVar2 == -1) goto LAB_140010780;
    *(short *)((longlong)param_2 + 10) = sVar2;
  }
  *(undefined1 *)(param_2 + 1) = 1;
LAB_140010788:
  if (*param_1 == 0) {
    if (*param_2 == 0) {
      return 1;
    }
  }
  else if (*param_2 != 0) {
    return 1;
  }
  return 0;
}

