// FUN_140012834 @ 140012834

longlong FUN_140012834(longlong *param_1,undefined8 *param_2,ulonglong param_3)

{
  longlong lVar1;
  longlong lVar2;
  size_t sVar3;
  int iVar4;
  ulonglong uVar5;
  ulonglong _Count;
  
  if ((longlong)param_3 < 1) {
    lVar2 = 0;
  }
  else if (param_1[0xd] == 0) {
    if (*(undefined8 **)param_1[7] == (undefined8 *)0x0) {
      iVar4 = 0;
    }
    else {
      iVar4 = *(int *)param_1[10];
    }
    _Count = param_3;
    if (iVar4 != 0) {
      uVar5 = param_3;
      if ((ulonglong)(longlong)iVar4 < param_3) {
        uVar5 = (longlong)iVar4;
      }
      FUN_140027850(param_2,*(undefined8 **)param_1[7],uVar5);
      param_2 = (undefined8 *)((longlong)param_2 + uVar5);
      _Count = param_3 - uVar5;
      *(int *)param_1[10] = *(int *)param_1[10] - (int)uVar5;
      *(longlong *)param_1[7] = *(longlong *)param_1[7] + (longlong)(int)uVar5;
    }
    if (param_1[0x10] != 0) {
      if (*(longlong **)param_1[3] == param_1 + 0xe) {
        lVar2 = param_1[0x11];
        lVar1 = param_1[0x12];
        *(longlong *)param_1[3] = lVar2;
        *(longlong *)param_1[7] = lVar2;
        *(int *)param_1[10] = (int)lVar1 - (int)lVar2;
      }
      do {
        if (_Count < 0x1000) {
          if (_Count != 0) {
            sVar3 = fread(param_2,1,_Count,(FILE *)param_1[0x10]);
            _Count = _Count - sVar3;
          }
          break;
        }
        sVar3 = fread(param_2,1,0xfff,(FILE *)param_1[0x10]);
        param_2 = (undefined8 *)((longlong)param_2 + sVar3);
        _Count = _Count - sVar3;
      } while (sVar3 == 0xfff);
    }
    lVar2 = param_3 - _Count;
  }
  else {
    lVar2 = FUN_140012964(param_1,param_2,param_3);
  }
  return lVar2;
}

