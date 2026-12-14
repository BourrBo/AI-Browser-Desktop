// FUN_140050c3c @ 140050c3c

bool FUN_140050c3c(uint *param_1)

{
  undefined8 uVar1;
  bool bVar2;
  uint local_res8 [2];
  
  FUN_14004d050(*param_1);
  FUN_14004d188(param_1[1]);
  local_res8[0] = 0;
  local_res8[1] = 0;
  uVar1 = fegetenv(local_res8);
  if (((int)uVar1 == 0) && (*param_1 == local_res8[0])) {
    bVar2 = param_1[1] != local_res8[1];
  }
  else {
    bVar2 = true;
  }
  return bVar2;
}

