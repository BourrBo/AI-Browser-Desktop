// FUN_140041364 @ 140041364

ulonglong FUN_140041364(ulonglong param_1,ulonglong param_2)

{
  if ((longlong)(param_2 ^ param_1) < 0) {
    param_1 = param_1 ^ 0x8000000000000000;
  }
  return param_1;
}

