// FUN_140016238 @ 140016238

longlong FUN_140016238(longlong *param_1,byte *param_2,uint param_3)

{
  longlong lVar1;
  int iVar2;
  byte *pbVar3;
  byte *pbVar4;
  byte *pbVar5;
  
  pbVar3 = param_2;
  if (0xf < *(ulonglong *)(param_2 + 0x18)) {
    pbVar3 = *(byte **)param_2;
  }
  lVar1 = *(longlong *)(param_2 + 0x10);
  pbVar3 = pbVar3 + lVar1;
  pbVar4 = param_2;
  if (0xf < *(ulonglong *)(param_2 + 0x18)) {
    pbVar4 = *(byte **)param_2;
  }
  if ((param_3 & 0x10) != 0) {
    if (*(ulonglong *)(param_2 + 0x18) < 0x10) {
      pbVar5 = param_2 + lVar1;
      pbVar4 = param_2;
    }
    else {
      pbVar5 = *(byte **)param_2 + lVar1;
      pbVar4 = *(byte **)param_2;
    }
    while ((pbVar4 != pbVar5 && (iVar2 = isspace((uint)*pbVar4), iVar2 != 0))) {
      pbVar4 = pbVar4 + 1;
    }
  }
  if ((param_3 & 0x20) != 0) {
    if (pbVar3 == pbVar4) {
      return -1;
    }
    do {
      pbVar5 = pbVar3 + -1;
      iVar2 = isspace((uint)*pbVar5);
      if (iVar2 == 0) break;
      pbVar3 = pbVar5;
    } while (pbVar5 != pbVar4);
  }
  if (pbVar3 == pbVar4) {
    return -1;
  }
  pbVar5 = param_2;
  if (0xf < *(ulonglong *)(param_2 + 0x18)) {
    pbVar5 = *(byte **)param_2;
  }
  if (0xf < *(ulonglong *)(param_2 + 0x18)) {
    param_2 = *(byte **)param_2;
  }
  FUN_1400169a8(param_1,param_2 + ((longlong)pbVar4 - (longlong)pbVar5),
                (longlong)pbVar3 - (longlong)pbVar4);
  return ((longlong)pbVar4 - (longlong)pbVar5) + -1 + ((longlong)pbVar3 - (longlong)pbVar4);
}

