// FUN_14003a934 @ 14003a934

undefined * FUN_14003a934(ulonglong param_1)

{
  int *piVar1;
  undefined **ppuVar2;
  
  if ((param_1 <= DAT_140060df0) &&
     ((piVar1 = (int *)FUN_140045ff4(), param_1 <= (ulonglong)(longlong)*piVar1 ||
      (DAT_140060de8 <= param_1)))) {
    piVar1 = (int *)FUN_140045ff4();
    if ((ulonglong)(longlong)*piVar1 < param_1) {
      param_1 = param_1 - DAT_140060de8;
      ppuVar2 = &PTR_s_address_in_use_140060e00;
    }
    else {
      ppuVar2 = FUN_140045fec();
    }
    return ppuVar2[param_1];
  }
  ppuVar2 = FUN_140045fec();
  piVar1 = (int *)FUN_140045ff4();
  return ppuVar2[*piVar1];
}

